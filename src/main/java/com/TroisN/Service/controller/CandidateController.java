package com.TroisN.Service.controller;

import com.TroisN.Service.dto.candidate.CandidateCreateRequest;
import com.TroisN.Service.dto.candidate.CandidatePatchRequest;
import com.TroisN.Service.dto.candidate.CandidateResponse;
import com.TroisN.Service.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/candidate")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService){
        this.candidateService = candidateService;
    }


    @GetMapping("/page")
    public Page<CandidateResponse> getAllCandidates(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return candidateService.getAllCandidates(page, size);
    }



    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public CandidateResponse createCandidate(
            @Valid @ModelAttribute CandidateCreateRequest dto,
            @RequestPart(value = "cv", required = false) MultipartFile cvFile
    ) throws IOException {
        return candidateService.createCandidate(dto, cvFile);
    }

    @GetMapping("/{id}")
    public CandidateResponse getCandidate(@PathVariable Long id){
        return candidateService.getCandidateDetails(id);
    }


    @DeleteMapping("/{id}")
    public void deleteCandidate(@PathVariable Long id){
        candidateService.deleteCandidate(id);
    }


    @PatchMapping("/{id}")
    public CandidateResponse patchCandidate(
            @PathVariable Long id,
            @Valid @RequestBody CandidatePatchRequest dto
    ) {
        return candidateService.patchCandidate(id, dto);
    }

    @PatchMapping(value = "/{id}/cv", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public CandidateResponse updateCandidateCv(
            @PathVariable Long id,
            @RequestPart("cv") MultipartFile cvFile
    ) throws IOException {
        return candidateService.updateCandidateCv(id, cvFile);
    }
}
