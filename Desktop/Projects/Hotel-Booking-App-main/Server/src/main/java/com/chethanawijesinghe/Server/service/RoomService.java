package com.chethanawijesinghe.Server.service;

import com.chethanawijesinghe.Server.dto.RoomDTO;

public interface RoomService {
    String addRoom(RoomDTO roomDTO);

    String deleteRoom(int roomId);
}
