package com.minimundos.room.reserve.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;

@Getter
@Setter
public class Reserve {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Set how the ID will be generated automatically by the DB.
                                            //AUTO -> JPA chooses the best type of generation based at the database.
                                            //IDENTITY -> Uses auto-increment of the database (auto-increment at MySQL is SERIAL at PostgreSQL)
                                            //SEQUENCE -> Uses a table/sequence apart to generate the IDs (Frequently used at PostgreSQL and Oracle).
                                            //TABLE -> Creates a table just to control the IDs (rarely used).
    private Long id;

    private String meetingName;

    private Integer guestsNumber;

    private LocalDateTime dateTimeStart;

    private LocalDateTime dateTimeFinish;

    @Enumerated(EnumType.STRING)
    private ReserveStatus status; //status - Waiting, Confirmed or Canceled.

    @ManyToOne
    @JoinColumn(name = "user_id") // Create inside the DB (reserve table) the column "user_id"
    private User user;

    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;

    }
