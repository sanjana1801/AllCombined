package com.example.TestExample;

import org.junit.Assert;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Map;

@SpringBootApplication
public class TestExampleApplication {

    public static void main(String[] args) {
        SpringApplication.run(TestExampleApplication.class, args);
        //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        testGymManager();
        testAverageWorkoutDurationPerMember();

        System.out.println(
                "All tests passed!");
    }

    public static void testGymManager() {

        System.out.println(
                "Running testGymManager");

        Gym manager =
                new Gym();

        Member m1 =
                new Member(
                        "M1",
                        "John",
                        Member.MembershipType.GOLD);

        Member m2 =
                new Member(
                        "M2",
                        "Alice",
                            Member.MembershipType.SILVER);

        manager.addMember(m1);
        manager.addMember(m2);

        manager.addWorkoutSession(
                new WorkoutSession(
                        m1,
                        60));

        manager.addWorkoutSession(
                new WorkoutSession(
                        m2,
                        90));

        manager.addWorkoutSession(
                new WorkoutSession(
                        m1,
                        30));

        Assert.assertEquals(
                2,
                manager.getTotalMembers());

        Assert.assertEquals(
                180,
                manager.getTotalWorkoutDuration());

        Assert.assertEquals(
                60.0,
                manager.getAverageWorkoutDuration(),
                0.001);
    }

    public static void
    testAverageWorkoutDurationPerMember() {

        System.out.println(
                "Running testAverageWorkoutDurationPerMember");

        Gym manager =
                new Gym();

        Member m1 =
                new Member(
                        "M1",
                        "John",
                        Member.MembershipType.GOLD);

        Member m2 =
                new Member(
                        "M2",
                        "Alice",
                        Member.MembershipType.SILVER);

        Member m3 =
                new Member(
                        "M3",
                        "Bob",
                        Member.MembershipType.BRONZE);

        manager.addMember(m1);
        manager.addMember(m2);
        manager.addMember(m3);

        manager.addWorkoutSession(
                new WorkoutSession(m1, 60));

        manager.addWorkoutSession(
                new WorkoutSession(m1, 90));

        manager.addWorkoutSession(
                new WorkoutSession(m1, 30));

        manager.addWorkoutSession(
                new WorkoutSession(m2, 40));

        manager.addWorkoutSession(
                new WorkoutSession(m2, 80));

        Map<String, Double> result =
                manager.getAverageWorkoutDurationPerMember();

        Assert.assertEquals(
                60.0,
                result.get("M1"),
                0.001);

        Assert.assertEquals(
                60.0,
                result.get("M2"),
                0.001);

        // Member with no sessions
        Assert.assertEquals(
                0.0,
                result.get("M3"),
                0.001);
    }
}

