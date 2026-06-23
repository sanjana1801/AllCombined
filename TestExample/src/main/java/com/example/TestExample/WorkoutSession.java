package com.example.TestExample;

class WorkoutSession {

    private Member member;
    private int durationMinutes;

    public WorkoutSession(
            Member member,
            int durationMinutes) {

        this.member = member;
        this.durationMinutes = durationMinutes;
    }

    public Member getMember() {
        return member;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
}