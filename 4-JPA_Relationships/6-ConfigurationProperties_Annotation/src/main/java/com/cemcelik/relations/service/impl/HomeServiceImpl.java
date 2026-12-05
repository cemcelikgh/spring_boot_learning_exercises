package com.cemcelik.relations.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cemcelik.relations.dto.HomeResponseDto;
import com.cemcelik.relations.dto.RoomResponseDto;
import com.cemcelik.relations.entity.Home;
import com.cemcelik.relations.entity.Room;
import com.cemcelik.relations.repository.HomeRepository;
import com.cemcelik.relations.service.HomeService;

@Service 
public class HomeServiceImpl implements HomeService {

  private final HomeRepository homeRepository;

  public HomeServiceImpl(HomeRepository homeRepository) {
    this.homeRepository = homeRepository;
  }

  @Override 
  @Transactional(readOnly = true) 
  public HomeResponseDto findHomeById(Long id) {
    Optional<Home> homeOptional = homeRepository.findById(id);
    if (homeOptional.isPresent()) {
      Home home = homeOptional.get();
      HomeResponseDto homeResponseDto = new HomeResponseDto();
      homeResponseDto.setId(home.getId());
      homeResponseDto.setPrice(home.getPrice());
      List<RoomResponseDto> roomResponseDtos = new ArrayList<>();
      for (Room room : home.getRooms()) {
        RoomResponseDto roomResponseDto = new RoomResponseDto();
        roomResponseDto.setId(room.getId());
        roomResponseDto.setRoomType(room.getRoomType());
        roomResponseDtos.add(roomResponseDto);
      }
      homeResponseDto.setRooms(roomResponseDtos);
      return homeResponseDto;
    }
    return null;
  }

}
