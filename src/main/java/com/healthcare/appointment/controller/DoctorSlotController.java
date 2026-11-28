package com.healthcare.appointment.controller;

import com.healthcare.appointment.dto.DoctorSlotRequest;
import com.healthcare.appointment.service.DoctorSlotService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/doctor-slots")
@RequiredArgsConstructor
@Tag(name = "Doctor Slot", description = "Doctor slot management")
public class DoctorSlotController {
    private final DoctorSlotService doctorSlotService;

    @Operation(summary = "Create a new doctor slot")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Doctor slot created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "409", description = "Slot already exists"),
            @ApiResponse(responseCode = "503", description = "Doctor service unavailable")
    })
    @PostMapping
    public ResponseEntity<String> createSlot(
            @Valid @RequestBody DoctorSlotRequest request
    ) {
        log.info("Doctor slot creation request received. doctorName={}, slotDate={}, slotTime={}",
                request.getDoctorName(),
                request.getSlotDate(),
                request.getSlotTime());

        doctorSlotService.createDoctorSlot(request);

        log.info("Doctor slot created successfully. doctorName={}, slotDate={}, slotTime={}",
                request.getDoctorName(),
                request.getSlotDate(),
                request.getSlotTime());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Doctor slot created successfully");
    }
}
