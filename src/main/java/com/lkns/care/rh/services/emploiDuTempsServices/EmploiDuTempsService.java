package com.lkns.care.rh.services.emploiDuTempsServices;

import com.lkns.care.rh.dao.*;
import com.lkns.care.rh.dto.emploiDuTemps.EmploiDuTempsDto;
import com.lkns.care.rh.dto.emploiDuTemps.EmploiDuTempsRequest;
import com.lkns.care.rh.dto.seance.SeanceDto;
import com.lkns.care.rh.dto.seance.SeanceRequest;
import com.lkns.care.rh.exception.EntityAlreadyExistsException;
import com.lkns.care.rh.exception.ResourceNotFoundException;

import com.lkns.care.rh.models.*;
import com.lkns.care.rh.services.seanceServices.SeanceMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors; 

@Service
@RequiredArgsConstructor
public class EmploiDuTempsService {

    private final EmploiDuTempsRepository emploiDuTempsRepository;
    private final SeanceRepository seanceRepository;
    private final ClassesRepository classesRepository;
    private final SemestreRepository semestreRepository;
    private final ModulePromotionRepository modulePromotionRepository;
    private final SalleRepository sallesRepository;

    private final EmploiDuTempsMapper emploiDuTempsMapper;
    private final SeanceMapper seanceMapper;

    
    public List<EmploiDuTempsDto> getAllEmploiDuTemps() {
        return emploiDuTempsRepository.findAll().stream()
                .map(emploiDuTempsMapper::toDto)
                .collect(Collectors.toList());
    }

    public EmploiDuTempsDto getEmploiDuTempsById(Long id) {
        EmploiDuTemps edt = emploiDuTempsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EmploiDuTemps not found with id: " + id));
        return emploiDuTempsMapper.toDto(edt);
    }

    public EmploiDuTempsDto createEmploiDuTemps(EmploiDuTempsRequest request) {
        // Check if an EmploiDuTemps already exists for this class and semester
        Classes classe = classesRepository.findById(request.getClasseId())
                .orElseThrow(() -> new ResourceNotFoundException("Classe not found with id: " + request.getClasseId()));
        Semestre semestre = semestreRepository.findById(request.getSemestreId())
                .orElseThrow(() -> new ResourceNotFoundException("Semestre not found with id: " + request.getSemestreId()));

        if (emploiDuTempsRepository.findByClasseAndSemestre(classe, semestre).isPresent()) {
            throw new EntityAlreadyExistsException("An EmploiDuTemps already exists for this Class and Semestre.");
        }

        EmploiDuTemps emploiDuTemps = emploiDuTempsMapper.toEntity(request);
        emploiDuTemps = emploiDuTempsRepository.save(emploiDuTemps);
        return emploiDuTempsMapper.toDto(emploiDuTemps);
    }

    public EmploiDuTempsDto updateEmploiDuTemps(Long id, EmploiDuTempsRequest request) {
        EmploiDuTemps existingEdt = emploiDuTempsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("EmploiDuTemps not found with id: " + id));
        emploiDuTempsMapper.updateEntityFromRequest(existingEdt, request);
        existingEdt = emploiDuTempsRepository.save(existingEdt);
        return emploiDuTempsMapper.toDto(existingEdt);
    }

    public void deleteEmploiDuTemps(Long id) {
        if (!emploiDuTempsRepository.existsById(id)) {
            throw new ResourceNotFoundException("EmploiDuTemps not found with id: " + id);
        }
        emploiDuTempsRepository.deleteById(id);
    }

    // --- CRUD for Seances (manual management) ---
    @Transactional
    public SeanceDto addSeance(SeanceRequest request) {
        EmploiDuTemps emploiDuTemps = emploiDuTempsRepository.findById(request.getEmploiDuTempsId())
                .orElseThrow(() -> new ResourceNotFoundException("EmploiDuTemps not found with id: " + request.getEmploiDuTempsId()));
        Salles salle = sallesRepository.findById(request.getSalleId())
                .orElseThrow(() -> new ResourceNotFoundException("Salle not found with id: " + request.getSalleId()));

        LocalTime newStart = LocalTime.parse(request.getHeureDebut());
        LocalTime newEnd = LocalTime.parse(request.getHeureFin());

        
        checkSeanceConflicts(request.getJour(), salle, newStart, newEnd, null); 

        Seance seance = seanceMapper.toEntity(request);
        seance.setEmploiDuTemps(emploiDuTemps); 
        seance = seanceRepository.save(seance);
        return seanceMapper.toDto(seance);
    }

    @Transactional
    public SeanceDto updateSeance(Long id, SeanceRequest request) {
        Seance existingSeance = seanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seance not found with id: " + id));
        Salles salle = sallesRepository.findById(request.getSalleId())
                .orElseThrow(() -> new ResourceNotFoundException("Salle not found with id: " + request.getSalleId()));

        LocalTime newStart = LocalTime.parse(request.getHeureDebut());
        LocalTime newEnd = LocalTime.parse(request.getHeureFin());

        // Check for conflicts, excluding the current seance being updated
        checkSeanceConflicts(request.getJour(), salle, newStart, newEnd, id);

        seanceMapper.updateEntityFromRequest(existingSeance, request);
        existingSeance = seanceRepository.save(existingSeance);
        return seanceMapper.toDto(existingSeance);
    }

    public void deleteSeance(Long id) {
        if (!seanceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Seance not found with id: " + id);
        }
        seanceRepository.deleteById(id);
    }

   
    private void checkSeanceConflicts(String jour, Salles salle, LocalTime newStart, LocalTime newEnd, Long excludedSeanceId) {
        
        List<Seance> conflictingSeances = seanceRepository.findByJourAndSalleAndHeureDebutBeforeAndHeureFinAfter(
                jour, salle, newEnd, newStart); 

        for (Seance existingSeance : conflictingSeances) {
            // Exclude the seance itself if it's an update operation
            if (excludedSeanceId != null && existingSeance.getId().equals(excludedSeanceId)) {
                continue;
            }
            throw new EntityAlreadyExistsException(
                    "Conflict detected: Salle " + salle.getCode() + " is already occupied on " + jour +
                            " from " + existingSeance.getHeureDebut() + " to " + existingSeance.getHeureFin() +
                            " by Module: " + existingSeance.getModulePromotion().getModuleReference().getLibelle()
            );
        }
    }

    @Transactional
    public EmploiDuTempsDto generateAutomaticTimetable(Long classeId, Long semestreId) {
        // === STEP 1: INITIAL DATA FETCHING (No change) ===
        Classes classe = classesRepository.findById(classeId)
                .orElseThrow(() -> new ResourceNotFoundException("Classe not found with id: " + classeId));
        Semestre semestre = semestreRepository.findById(semestreId)
                .orElseThrow(() -> new ResourceNotFoundException("Semestre not found with id: " + semestreId));
        
        List<ModulePromotion> modulesForPromotion = modulePromotionRepository.findByPromotionAndSemestre(classe.getPromotion(), semestre);
        if (modulesForPromotion.isEmpty()) {
            throw new IllegalArgumentException("No modules defined for this promotion and semester.");
        }
        
        List<Salles> availableSalles = sallesRepository.findAll();
        if (availableSalles.isEmpty()) {
            throw new IllegalArgumentException("No available rooms to create timetable.");
        }

        // === STEP 2: SETUP & CLEANUP (No change) ===
        EmploiDuTemps emploiDuTemps = emploiDuTempsRepository.findByClasseAndSemestre(classe, semestre)
                .orElseGet(() -> {
                    EmploiDuTemps newEdt = new EmploiDuTemps();
                   
                    newEdt.setClasse(classe);
                    newEdt.setSemestre(semestre);
                    return emploiDuTempsRepository.save(newEdt);
                });

        seanceRepository.deleteAll(emploiDuTemps.getSeances());
        emploiDuTemps.getSeances().clear();

        // === STEP 3: DEFINE CONSTRAINTS AND TIME SLOTS (No change) ===
        final int sessionDurationMinutes = 90;
        final List<String> jours = List.of("LUNDI", "MARDI", "MERCREDI", "JEUDI", "VENDREDI", "SAMEDI");
        List<LocalTime> timeSlots = generateTimeSlots(sessionDurationMinutes);
        
        // === STEP 4: PREPARE DATA STRUCTURES FOR SCHEDULING (MODIFIED) ===
        // MODIFIED: This now creates requests for the weekly hours, not the total semester volume.
        List<ModulePromotion> sessionRequests = createWeeklySessionRequests(modulesForPromotion);
        Collections.shuffle(sessionRequests);

        // NOUVEAU: Structure to track if the CLASS itself is busy at a certain time
        Map<String, Boolean> classTimeSlotUsage = new HashMap<>(); // Key: "LUNDI:08:30", Value: true/false

        Map<String, Set<Long>> dailySalleUsage = new HashMap<>();
        Map<String, Set<Long>> dailyTeacherUsage = new HashMap<>();
        
        // === STEP 5: THE SCHEDULING ALGORITHM (MODIFIED) ===
        List<Seance> generatedSeances = new ArrayList<>();

        for (ModulePromotion moduleRequest : sessionRequests) {
            boolean placed = false;
            for (String jour : jours) {
                if (placed) break;
                for (LocalTime startTime : timeSlots) {
                    if (placed) break;
                    
                    Enseignant enseignant = moduleRequest.getEnseignantResponsable();
                    Long enseignantId = (enseignant != null) ? enseignant.getId() : -1L;
                    String slotKey = jour + ":" + startTime;

                    // NOUVEAU: Check if the class itself is already scheduled for another session at this time
                    boolean isClassOccupied = classTimeSlotUsage.getOrDefault(slotKey, false);
                    if (isClassOccupied) {
                        continue; // Class is busy, try next slot
                    }

                    for (Salles salle : availableSalles) {
                        boolean isSalleOccupied = dailySalleUsage.computeIfAbsent(slotKey, k -> new HashSet<>()).contains(salle.getId());
                        boolean isTeacherOccupied = (enseignantId != -1L) && dailyTeacherUsage.computeIfAbsent(slotKey, k -> new HashSet<>()).contains(enseignantId);
                        
                        if (!isSalleOccupied && !isTeacherOccupied) {
                            LocalTime endTime = startTime.plusMinutes(sessionDurationMinutes);
                            Seance newSeance = Seance.builder()
                                    .jour(jour)
                                    .heureDebut(startTime)
                                    .heureFin(endTime)
                                    .type(Seance.TypeSeance.COURS)
                                    .emploiDuTemps(emploiDuTemps)
                                    .modulePromotion(moduleRequest)
                                    .salle(salle)
                                    .build();
                            
                            generatedSeances.add(newSeance);

                            // Mark all resources as used for this slot
                            classTimeSlotUsage.put(slotKey, true); // The class is now busy
                            dailySalleUsage.get(slotKey).add(salle.getId());
                            if (enseignantId != -1L) {
                                dailyTeacherUsage.get(slotKey).add(enseignantId);
                            }
                            
                            placed = true;
                            break; // Room found, move to the next session request
                        }
                    }
                }
            }
        }

        if (generatedSeances.size() != sessionRequests.size()) {
             System.out.println("Warning: Could not place all requested sessions. Placed " + generatedSeances.size() + "/" + sessionRequests.size());
        }

        // === STEP 6: SAVE AND RETURN (No change) ===
        seanceRepository.saveAll(generatedSeances);
        
        EmploiDuTemps finalEdt = emploiDuTempsRepository.findById(emploiDuTemps.getId()).get();
        return emploiDuTempsMapper.toDto(finalEdt);
    }
    
    private List<LocalTime> generateTimeSlots(int durationMinutes) {
        List<LocalTime> slots = new ArrayList<>();
        // Morning window: 8:30 -> 12:30
        LocalTime morningSlot = LocalTime.of(8, 30);
        while (!morningSlot.plusMinutes(durationMinutes).isAfter(LocalTime.of(12, 30))) {
            slots.add(morningSlot);
            morningSlot = morningSlot.plusMinutes(durationMinutes);
        }
        // Afternoon window: 14:30 -> 18:30
        LocalTime afternoonSlot = LocalTime.of(14, 30);
        while (!afternoonSlot.plusMinutes(durationMinutes).isAfter(LocalTime.of(18, 30))) {
            slots.add(afternoonSlot);
            afternoonSlot = afternoonSlot.plusMinutes(durationMinutes);
        }
        return slots;
    }

    /**
     * MODIFIED: Creates session requests based on a fixed weekly duration (max 4 hours).
     * This method now creates two 90-minute sessions (total 3 hours) for each module per week.
     */
    private List<ModulePromotion> createWeeklySessionRequests(List<ModulePromotion> modules) {
        List<ModulePromotion> requests = new ArrayList<>();
        final int sessionsPerWeek = 2; // Two 90-minute sessions = 3 hours, which is <= 4 hours.

        for (ModulePromotion mp : modules) {
            for (int i = 0; i < sessionsPerWeek; i++) {
                requests.add(mp);
            }
        }
        return requests;
    }


  }
