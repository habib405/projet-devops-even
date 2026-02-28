package com.projet.ProjetCI.CD.service;

import com.projet.ProjetCI.CD.dto.TicketTypeRequest;
import com.projet.ProjetCI.CD.entity.Event;
import com.projet.ProjetCI.CD.entity.TicketType;
import com.projet.ProjetCI.CD.exception.ResourceNotFoundException;
import com.projet.ProjetCI.CD.repository.TicketTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TicketTypeService {

    private final TicketTypeRepository ticketTypeRepository;
    private final EventService eventService;

    @Transactional
    public TicketType create(TicketTypeRequest request) {
        Event event = eventService.findById(request.getEventId());
        TicketType tt = TicketType.builder()
                .event(event)
                .name(request.getName())
                .price(request.getPrice())
                .totalQuantity(request.getTotalQuantity())
                .soldQuantity(0)
                .build();
        return ticketTypeRepository.save(tt);
    }

    public List<TicketType> findByEvent(UUID eventId) {
        return ticketTypeRepository.findByEventId(eventId);
    }

    public TicketType findById(UUID id) {
        return ticketTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TicketType not found: " + id));
    }

    @Transactional
    public TicketType update(UUID id, TicketTypeRequest request) {
        TicketType tt = findById(id);
        tt.setName(request.getName());
        tt.setPrice(request.getPrice());
        tt.setTotalQuantity(request.getTotalQuantity());
        return ticketTypeRepository.save(tt);
    }

    public void delete(UUID id) {
        ticketTypeRepository.delete(findById(id));
    }
}
