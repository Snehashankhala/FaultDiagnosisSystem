package com.sneha.fault_diagnosis.controller;

import com.sneha.fault_diagnosis.model.FaultLog;
import com.sneha.fault_diagnosis.service.GroqService;
import com.sneha.fault_diagnosis.service.FaultHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class DiagnosisController {

    @Autowired
    private GroqService groqService;

    @Autowired
    private FaultHistoryService faultHistoryService;

    @PostMapping("/diagnose")
    public FaultLog diagnose(@RequestBody FaultLog request) {

        String diagnosis = groqService.diagnose(request.getErrorLog(), request.getMachineType(), "diagnosis");
        String fix = groqService.diagnose(request.getErrorLog(), request.getMachineType(), "fix");
        String prediction = groqService.diagnose(request.getErrorLog(), request.getMachineType(), "prediction");
        String severity = groqService.diagnose(request.getErrorLog(), request.getMachineType(), "severity");

        FaultLog log = new FaultLog();
        log.setErrorLog(request.getErrorLog());
        log.setMachineType(request.getMachineType());
        log.setDiagnosis(diagnosis);
        log.setSuggestedFix(fix);
        log.setPrediction(prediction);
        log.setSeverity(severity.trim());

        return faultHistoryService.save(log);
    }

    @GetMapping("/history")
    public List<FaultLog> getHistory() {
        return faultHistoryService.getAllHistory();
    }
}