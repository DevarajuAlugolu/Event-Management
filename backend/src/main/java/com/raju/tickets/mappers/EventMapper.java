package com.raju.tickets.mappers;

import com.raju.tickets.domain.CreateEventRequest;
import com.raju.tickets.domain.CreateTicketTypeRequest;
import com.raju.tickets.domain.UpdateEventRequest;
import com.raju.tickets.domain.UpdateTicketTypeRequest;
import com.raju.tickets.domain.dtos.CreateEventRequestDto;
import com.raju.tickets.domain.dtos.CreateEventResponseDto;
import com.raju.tickets.domain.dtos.CreateTicketTypeRequestDto;
import com.raju.tickets.domain.dtos.GetEventDetailsResponseDto;
import com.raju.tickets.domain.dtos.GetEventDetailsTicketTypesResponseDto;
import com.raju.tickets.domain.dtos.GetPublishedEventDetailsResponseDto;
import com.raju.tickets.domain.dtos.GetPublishedEventDetailsTicketTypesResponseDto;
import com.raju.tickets.domain.dtos.ListEventResponseDto;
import com.raju.tickets.domain.dtos.ListEventTicketTypeResponseDto;
import com.raju.tickets.domain.dtos.ListPublishedEventResponseDto;
import com.raju.tickets.domain.dtos.UpdateEventRequestDto;
import com.raju.tickets.domain.dtos.UpdateEventResponseDto;
import com.raju.tickets.domain.dtos.UpdateTicketTypeRequestDto;
import com.raju.tickets.domain.dtos.UpdateTicketTypeResponseDto;
import com.raju.tickets.domain.entities.Event;
import com.raju.tickets.domain.entities.TicketType;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

  CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);

  CreateEventRequest fromDto(CreateEventRequestDto dto);

  CreateEventResponseDto toDto(Event event);

  ListEventTicketTypeResponseDto toDto(TicketType ticketType);

  ListEventResponseDto toListEventResponseDto(Event event);

  GetEventDetailsTicketTypesResponseDto toGetEventDetailsTicketTypesResponseDto(
      TicketType ticketType);

  GetEventDetailsResponseDto toGetEventDetailsResponseDto(Event event);

  UpdateTicketTypeRequest fromDto(UpdateTicketTypeRequestDto dto);

  UpdateEventRequest fromDto(UpdateEventRequestDto dto);

  UpdateTicketTypeResponseDto toUpdateTicketTypeResponseDto(TicketType ticketType);

  UpdateEventResponseDto toUpdateEventResponseDto(Event event);

  ListPublishedEventResponseDto toListPublishedEventResponseDto(Event event);

  GetPublishedEventDetailsTicketTypesResponseDto toGetPublishedEventDetailsTicketTypesResponseDto(
      TicketType ticketType);

  GetPublishedEventDetailsResponseDto toGetPublishedEventDetailsResponseDto(Event event);
}
