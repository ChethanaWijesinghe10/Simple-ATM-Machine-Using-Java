package com.chethanawijesinghe.Server.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "booked_room")
public class BookedRoom {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "booking_id", nullable = false)
    private int bookingId;

    @Column(name = "checkin_date", nullable = false)
    private LocalDate checkInDate;

    @Column(name = "checkout_date", nullable = false)
    private LocalDate checkOutDate;

    @Column(name = "guest_name", length = 225, nullable = false)
    private String guestName;

    @Column(name = "guest_email", length = 225, nullable = false)
    private String guestEmail;

    @Column(name = "no_of_adults", nullable = false)
    private int noOfAdults;

    @Column(name = "no_of_children", nullable = false)
    private int noOfChildren;

    @Column(name = "total_no_of_guests", nullable = false)
    private int totalNoOfGuests;

    @Column(name = "booking_confirmation_code", length = 225, nullable = false)
    private String bookingConfirmationCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    public void calculateTotalNoOfGuests() {

        this.totalNoOfGuests = this.noOfAdults + this.noOfChildren;
    }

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
