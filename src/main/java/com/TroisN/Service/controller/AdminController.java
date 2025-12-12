package com.TroisN.Service.controller;

import com.TroisN.Service.dto.admin.AdminCreateRequest;
import com.TroisN.Service.dto.admin.AdminPatchRequest;
import com.TroisN.Service.dto.admin.AdminResponse;
import com.TroisN.Service.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService){
        this.adminService = adminService;
    }

    @GetMapping
    public Page<AdminResponse> getAllAdmins(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size

    ){
        return adminService.getAllAdmins(page, size);
    }

    @GetMapping("/{id}")
    public AdminResponse getAdminDetails(@PathVariable Long id){
        return adminService.getAdminDetails(id);
    }

    @PostMapping
    public AdminResponse createAdmin(
            @Valid @ModelAttribute AdminCreateRequest dto
            ) throws IOException {

        return adminService.createAdmin(dto);
    }

    @DeleteMapping("/{id}")
    public void deleteAdmin(@PathVariable Long id){
        adminService.deleteAdmin(id);
    }

    @PatchMapping("/{id}")
    public AdminResponse patchAdmin(
            @PathVariable Long id,
            @Valid @ModelAttribute AdminPatchRequest dto
            ){
        return adminService.patchAdmin(dto,id);
    }


}
