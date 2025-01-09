package com.chethanawijesinghe.Server.dto;

import com.chethanawijesinghe.Server.entity.Room;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookedRoomDTO {
    private int bookingId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String guestName;
    private String guestEmail;
    private int noOfAdults;
    private int noOfChildren;
    private int totalNoOfGuest;
    private String bookingConfirmationCode  ;
    private Room room;



    //method to take total no of guests

    public  void  calculateTotalNoOfGuests(){
        this.totalNoOfGuest=this.noOfAdults+this.noOfChildren;

    }
    //if users change numbers by using these they change automatically
    public void setNoOfAdults(int noOfAdults) {
        this.noOfAdults = noOfAdults;
        calculateTotalNoOfGuests();
    }

    public void setNoOfChildren(int noOfChildren) {
        this.noOfChildren = noOfChildren;
        calculateTotalNoOfGuests();
    }

    public void setBookingConfirmationCode(String bookingConfirmationCode) {
        this.bookingConfirmationCode = bookingConfirmationCode;
    }
}
