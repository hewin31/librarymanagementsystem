package models;

import java.util.ArrayList;
import java.util.Random;

public class Member {
    Random random = new Random();
    int member_id= random.nextInt();
    String member_name= null;
    int member_number ;
    ArrayList <Integer> active_ticket_id;
    Member(String name, int number)
    {
        member_name= name;
        member_number= number;
        active_ticket_id= new ArrayList<>();
    }
}
