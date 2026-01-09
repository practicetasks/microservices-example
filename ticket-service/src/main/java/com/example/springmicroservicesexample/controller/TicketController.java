package com.example.springmicroservicesexample.controller;

import com.example.springmicroservicesexample.dto.BuyTicketDto;
import com.example.springmicroservicesexample.dto.NotificationCreateDto;
import com.example.springmicroservicesexample.model.Ticket;
import com.example.springmicroservicesexample.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Slf4j
@RestController
@RequestMapping("/tickets")
public class TicketController {
    private final RestTemplate restTemplate;
    private final TicketRepository ticketRepository;
    private final String notificationServerHost;
    private final String bankServerHost;

    public TicketController(@Value("${bank.server.url}") String bankServerHost,
                            @Value("${notifications.server.url}") String notificationServerHost,
                            TicketRepository ticketRepository
    ) {
        this.notificationServerHost = notificationServerHost;
        this.bankServerHost = bankServerHost;
        this.ticketRepository = ticketRepository;
        this.restTemplate = new RestTemplate();
    }

    @PostMapping("/buy")
    public String buyTicket(@RequestBody BuyTicketDto dto) {
        try {
            ResponseEntity<String> checkResponse = restTemplate.postForEntity(
                    bankServerHost + "/balance/check?name={name}&sum=500",
                    null,
                    String.class,
                    dto.getName()
            );
        } catch (HttpClientErrorException e) {
            return "FAILED: " + e.getResponseBodyAsString();
        }

        Ticket ticket = new Ticket();
        ticket.setName(dto.getName());
        ticket.setDest(dto.getDest());
        ticket.setSource(dto.getSource());
        ticket.setCreatedAt(LocalDateTime.now());

        ticketRepository.save(ticket);

        NotificationCreateDto notification = new NotificationCreateDto();
        notification.setMessage("билет куплен");
        notification.setName(dto.getName());

        ResponseEntity<String> response = restTemplate.postForEntity(notificationServerHost + "/notifications", notification, String.class);
        log.info("запрос на уведомление {}", response);

        // отправить запрос на уведомление
        return "OK";
    }
}
