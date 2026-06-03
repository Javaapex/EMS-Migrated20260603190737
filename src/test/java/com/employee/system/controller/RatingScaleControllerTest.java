package com.employee.system.controller;

.employee.system.controller;

import com.employee.system.dto.RatingScaleDTO;
import com.employee.system.service.RatingScaleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RatingScaleControllerTest {

    @Mock
    private RatingScaleService ratingScaleService;

    @InjectMocks
    private RatingScaleController ratingScaleController;

    @BeforeEach
    void setup() {
        ratingScaleController = new RatingScaleController(ratingScaleService);
    }

    @Test
    void testGetRatingScaleById() {
        // Arrange
        Long id = 1L;
        RatingScaleDTO ratingScale = new RatingScaleDTO();
        when(ratingScaleService.getRatingScaleById(id)).thenReturn(ratingScale);

        // Act
        ResponseEntity<RatingScaleDTO> response = ratingScaleController.getRatingScaleById(id);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(ratingScale, response.getBody());
    }

    @Test
    void testGetRatingScaleByIdNotFound() {
        // Arrange
        Long id = 1L;
        when(ratingScaleService.getRatingScaleById(id)).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> ratingScaleController.getRatingScaleById(id));
    }

    @Test
    void testGetRatingScaleByValue() {
        // Arrange
        Integer value = 1;
        RatingScaleDTO ratingScale = new RatingScaleDTO();
        when(ratingScaleService.getRatingScaleByValue(value)).thenReturn(ratingScale);

        // Act
        ResponseEntity<RatingScaleDTO> response = ratingScaleController.getRatingScaleByValue(value);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(ratingScale, response.getBody());
    }

    @Test
    void testGetRatingScaleByValueNotFound() {
        // Arrange
        Integer value = 1;
        when(ratingScaleService.getRatingScaleByValue(value)).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> ratingScaleController.getRatingScaleByValue(value));
    }

    @Test
    void testGetAllActiveRatingScales() {
        // Arrange
        List<RatingScaleDTO> ratingScales = List.of(new RatingScaleDTO());
        when(ratingScaleService.getAllActiveRatingScales()).thenReturn(ratingScales);

        // Act
        ResponseEntity<List<RatingScaleDTO>> response = ratingScaleController.getAllActiveRatingScales();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(ratingScales, response.getBody());
    }

    @Test
    void testGetAllRatingScales() {
        // Arrange
        List<RatingScaleDTO> ratingScales = List.of(new RatingScaleDTO());
        when(ratingScaleService.getAllRatingScales()).thenReturn(ratingScales);

        // Act
        ResponseEntity<List<RatingScaleDTO>> response = ratingScaleController.getAllRatingScales();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(ratingScales, response.getBody());
    }

    @Test
    void testCreateRatingScale() {
        // Arrange
        RatingScaleDTO ratingScaleDTO = new RatingScaleDTO();
        RatingScaleDTO createdRatingScale = new RatingScaleDTO();
        when(ratingScaleService.createRatingScale(any(RatingScaleDTO.class))).thenReturn(createdRatingScale);

        // Act
        ResponseEntity<RatingScaleDTO> response = ratingScaleController.createRatingScale(ratingScaleDTO);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(createdRatingScale, response.getBody());
    }

    @Test
    void testUpdateRatingScale() {
        // Arrange
        Long id = 1L;
        RatingScaleDTO ratingScaleDTO = new RatingScaleDTO();
        RatingScaleDTO updatedRatingScale = new RatingScaleDTO();
        when(ratingScaleService.updateRatingScale(id, any(RatingScaleDTO.class))).thenReturn(updatedRatingScale);

        // Act
        ResponseEntity<RatingScaleDTO> response = ratingScaleController.updateRatingScale(id, ratingScaleDTO);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(updatedRatingScale, response.getBody());
    }

    @Test
    void testDeleteRatingScale() {
        // Arrange
        Long id = 1L;
        when(ratingScaleService.deleteRatingScale(id)).thenReturn(null);

        // Act
        ResponseEntity<Void> response = ratingScaleController.deleteRatingScale(id);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }
}