package com.example.sweetshop.inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InventoryServiceTest {

    private InventoryRepository inventoryRepository;
    private InventoryService inventoryService;

    @BeforeEach
    void setUp() {
        inventoryRepository = mock(InventoryRepository.class);
        inventoryService = new InventoryService(inventoryRepository);
    }

    @Test
    void shouldUpdateStock() {
        Inventory item = new Inventory();
        item.setSweetName("Barfi");
        item.setQuantity(10);

        when(inventoryRepository.save(item)).thenReturn(item);

        Inventory result = inventoryService.updateStock(item);

        assertEquals(10, result.getQuantity());
        verify(inventoryRepository).save(item);
    }
}