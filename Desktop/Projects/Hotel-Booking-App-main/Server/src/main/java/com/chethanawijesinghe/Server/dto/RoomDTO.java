package com.chethanawijesinghe.Server.dto;

import com.chethanawijesinghe.Server.entity.BookedRoom;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.sql.Blob;
import java.util.List;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class RoomDTO {

    private int roomId;
    private String roomType;
    private double roomPrice;
    private boolean isBooked=false;
  //  private Blob photo;
   // private List<BookedRoom> bookings;
}
