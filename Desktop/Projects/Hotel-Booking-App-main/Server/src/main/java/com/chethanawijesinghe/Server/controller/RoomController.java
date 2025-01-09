package com.chethanawijesinghe.Server.controller;

import com.chethanawijesinghe.Server.dto.RoomDTO;
import com.chethanawijesinghe.Server.service.RoomService;
import com.chethanawijesinghe.Server.util.StandardResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/room")
@CrossOrigin
public class RoomController {

    @Autowired
    RoomService roomService;


    //to add a room
   /* public RoomDTO addRoom(@RequestBody RoomDTO roomDTO){
      return roomService.addRoom(roomDTO);

    }/*/
    @PostMapping(path = "/add_room")
    public ResponseEntity<StandardResponse> addRoom(@RequestBody RoomDTO roomDTO){
     String roomDTOS=roomService.addRoom(roomDTO);
        return new ResponseEntity<StandardResponse>(
                new StandardResponse(200,"Success",roomDTOS),
                HttpStatus.OK
        );
    }

    //delete room
@DeleteMapping(path="/delete-room/{id}")
    public ResponseEntity<StandardResponse> deleteRoom(@PathVariable (value="id")int roomId){
        String deleted=roomService.deleteRoom(roomId);
    return new ResponseEntity<StandardResponse>(
            new StandardResponse(200,"Successfully deleted",deleted),
            HttpStatus.OK
    );
}






}
