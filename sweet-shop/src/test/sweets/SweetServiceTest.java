package com.example.sweetshop.sweets;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SweetServiceTest {

    private SweetRepository sweetRepository;
    private SweetService sweetService;

    @BeforeEach
    void setUp() {
        sweetRepository = mock(SweetRepository.class);
        sweetService = new SweetService(sweetRepository);
    }

    @Test
    void shouldAddSweet() {
        Sweet sweet = new Sweet();
        sweet.setName("Ladoo");

        when(sweetRepository.save(sweet)).thenReturn(sweet);

        Sweet result = sweetService.addSweet(sweet);

        assertEquals("Ladoo", result.getName());
        verify(sweetRepository).save(sweet);
    }

    @Test
    void shouldReturnAllSweets() {
        when(sweetRepository.findAll())
                .thenReturn(List.of(new Sweet(), new Sweet()));

        List<Sweet> sweets = sweetService.getAll();

        assertEquals(2, sweets.size());
        verify(sweetRepository).findAll();
    }
}