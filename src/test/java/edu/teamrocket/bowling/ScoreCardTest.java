package edu.teamrocket.bowling;

import edu.teamrocket.bowling.domain.ScoreCard;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ScoreCardTest {
    
    @Test
    public void testHittingPinsRegular() {

       String pins = new String("12345123451234512345");
       int total = 60;
       ScoreCard scoreCard  = new ScoreCard(pins);

       assertEquals(total, scoreCard.calculatePoints());
    }


}
