package com.example.bookmyshow.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.dialect.BooleanDecoder;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Booking extends BaseModel{
    private int amount;
//    1 : M
    ////    B : P
//    1:1

    @OneToMany(mappedBy = "booking")
    private List<Payment> payments;
//1: 1
    ////    B : U
//    M:1

    @ManyToOne
    private User bookedBy;
    private Date bookingDate;

    @Enumerated(value = EnumType.STRING)
    private BookingStatus bookingStatus;

    @OneToMany
    @JoinColumn(name= "booking_id")
    private List<ShowSeat> showSeats;
}
