package com.chethanawijesinghe.Server.service.impl;

import com.chethanawijesinghe.Server.dto.RoomDTO;
import com.chethanawijesinghe.Server.entity.Room;
import com.chethanawijesinghe.Server.repository.RoomRepository;
import com.chethanawijesinghe.Server.service.RoomService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

@Service
public class RoomServiceImpl implements RoomService {

    @Autowired
    private RoomRepository roomRepository;
    @Autowired
    private ModelMapper modelMapper;

    @Override
    public String addRoom(RoomDTO roomDTO) {
        Room room= modelMapper.map(roomDTO,Room.class);
        if(!roomRepository.existsById(room.getRoomId())){
            roomRepository.save(room);
            return "Room Saved Successfully";
        }
        else {
            throw new DuplicateKeyException("Already in the list");
        }

    }

    @Override
    public String deleteRoom(int roomId) {
        if(roomRepository.existsById(roomId)){
            roomRepository.deleteById(roomId);
            return "Deleted Successfully";
        }
        else {
            return  "No Room found in that id.";
        }
    }


    //to get by id

}
