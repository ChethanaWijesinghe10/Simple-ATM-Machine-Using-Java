package com.chethanawijesinghe.Server.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.sql.Blob;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "room")
@Data
@AllArgsConstructor

public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_id", nullable = false)
    private int roomId;



    @Column(name = "room_type", length = 100, nullable = false)
    private String roomType;

    @Column(name = "room_price", nullable = false)
    private double roomPrice;

    @Column(name = "is_booked", columnDefinition = "boolean default false")
    private boolean isBooked = false;

   // @OneToMany(mappedBy = "room", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
   @OneToMany(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<BookedRoom> bookings ;

    //@Lob
   // private Blob photo;

    public Room(){
        this.bookings=new ArrayList<>();
    }

    public void addBooking(BookedRoom booking){
        if(bookings==null){
            bookings=new ArrayList<>();
        }
        bookings.add(booking);
        booking.setRoom(this);
        isBooked=true;

    }
}
