package com.employee.system.controller;

.employee.system.controller;

import com.employee.system.dto.AttendanceDTO;
import com.employee.system.service.AttendanceService;
import com.employee.system.service.AttendanceSummary;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceControllerTest {

    @Mock
    private AttendanceService attendanceService;

    @InjectMocks
    private AttendanceController attendanceController;

    @BeforeEach
    void setup() {
        attendanceController = new AttendanceController(attendanceService);
    }

    @Test
    void markAttendance_ReturnsCreatedAttendance() {
        // Arrange
        AttendanceDTO attendanceDTO = new AttendanceDTO();
        when(attendanceService.markAttendance(any(AttendanceDTO.class))).thenReturn(attendanceDTO);

        // Act
        ResponseEntity<AttendanceDTO> response = attendanceController.markAttendance(attendanceDTO);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isEqualTo(attendanceDTO);
    }

    @Test
    void markAttendance_ThrowsException() {
        // Arrange
        when(attendanceService.markAttendance(any(AttendanceDTO.class))).thenThrow(new RuntimeException());

        // Act and Assert
        assertThrows(RuntimeException.class, () -> attendanceController.markAttendance(new AttendanceDTO()));
    }

    @Test
    void getAttendanceById_ReturnsAttendance() {
        // Arrange
        Long id = 1L;
        AttendanceDTO attendance = new AttendanceDTO();
        when(attendanceService.getAttendanceById(id)).thenReturn(attendance);

        // Act
        ResponseEntity<AttendanceDTO> response = attendanceController.getAttendanceById(id);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(attendance);
    }

    @Test
    void getAttendanceById_ReturnsNull() {
        // Arrange
        Long id = 1L;
        when(attendanceService.getAttendanceById(id)).thenReturn(null);

        // Act
        ResponseEntity<AttendanceDTO> response = attendanceController.getAttendanceById(id);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isNull();
    }

    @Test
    void getAttendanceByEmployeeAndDate_ReturnsAttendance() {
        // Arrange
        Long employeeId = 1L;
        LocalDate date = LocalDate.now();
        AttendanceDTO attendance = new AttendanceDTO();
        when(attendanceService.getAttendanceByEmployeeAndDate(employeeId, date)).thenReturn(attendance);

        // Act
        ResponseEntity<AttendanceDTO> response = attendanceController.getAttendanceByEmployeeAndDate(employeeId, date);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(attendance);
    }

    @Test
    void getAttendanceByEmployee_ReturnsAttendanceList() {
        // Arrange
        Long employeeId = 1L;
        List<AttendanceDTO> attendanceList = List.of(new AttendanceDTO());
        when(attendanceService.getAttendanceByEmployee(employeeId)).thenReturn(attendanceList);

        // Act
        ResponseEntity<List<AttendanceDTO>> response = attendanceController.getAttendanceByEmployee(employeeId);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(attendanceList);
    }

    @Test
    void getAttendanceByDateRange_ReturnsAttendanceList() {
        // Arrange
        Long employeeId = 1L;
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = LocalDate.now();
        List<AttendanceDTO> attendanceList = List.of(new AttendanceDTO());
        when(attendanceService.getAttendanceByDateRange(employeeId, startDate, endDate)).thenReturn(attendanceList);

        // Act
        ResponseEntity<List<AttendanceDTO>> response = attendanceController.getAttendanceByDateRange(employeeId, startDate, endDate);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(attendanceList);
    }

    @Test
    void getAllAttendanceByDateRange_ReturnsAttendanceList() {
        // Arrange
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = LocalDate.now();
        List<AttendanceDTO> attendanceList = List.of(new AttendanceDTO());
        when(attendanceService.getAllAttendanceByDateRange(startDate, endDate)).thenReturn(attendanceList);

        // Act
        ResponseEntity<List<AttendanceDTO>> response = attendanceController.getAllAttendanceByDateRange(startDate, endDate);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(attendanceList);
    }

    @Test
    void updateAttendance_ReturnsUpdatedAttendance() {
        // Arrange
        Long id = 1L;
        AttendanceDTO attendanceDTO = new AttendanceDTO();
        when(attendanceService.updateAttendance(id, attendanceDTO)).thenReturn(attendanceDTO);

        // Act
        ResponseEntity<AttendanceDTO> response = attendanceController.updateAttendance(id, attendanceDTO);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(attendanceDTO);
    }

    @Test
    void updateAttendance_ThrowsException() {
        // Arrange
        Long id = 1L;
        when(attendanceService.updateAttendance(id, any(AttendanceDTO.class))).thenThrow(new RuntimeException());

        // Act and Assert
        assertThrows(RuntimeException.class, () -> attendanceController.updateAttendance(id, new AttendanceDTO()));
    }

    @Test
    void deleteAttendance_ReturnsNoContent() {
        // Arrange
        Long id = 1L;
        attendanceService.deleteAttendance(id);

        // Act
        ResponseEntity<Void> response = attendanceController.deleteAttendance(id);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NO_CONTENT);
    }

    @Test
    void getAttendanceSummary_ReturnsAttendanceSummary() {
        // Arrange
        Long employeeId = 1L;
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = LocalDate.now();
        AttendanceSummary summary = new AttendanceSummary();
        when(attendanceService.getAttendanceSummary(employeeId, startDate, endDate)).thenReturn(summary);

        // Act
        ResponseEntity<AttendanceSummary> response = attendanceController.getAttendanceSummary(employeeId, startDate, endDate);

        // Assert
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(summary);
    }
}