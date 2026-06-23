package com.example.TestExample;

import java.util.*;

class Gym {
    private List<Member> members =
            new ArrayList<>();

    private List<WorkoutSession> sessions =
            new ArrayList<>();

    public void addMember(Member member) {
        members.add(member);
    }

    public void addWorkoutSession(
            WorkoutSession session) {

        sessions.add(session);
    }

    public int getTotalMembers() {
        return members.size();
    }

    public int getTotalWorkoutDuration() {

        int total = 0;

        for (WorkoutSession session : sessions) {
            total += session.getDurationMinutes();
        }

        return total;
    }

    public double getAverageWorkoutDuration() {

        if (sessions.isEmpty()) {
            return 0.0;
        }

        int total = getTotalWorkoutDuration();

        // BUG EXISTS HERE
        return total / sessions.size();
    }

    /*
     * TASK 2
     *
     * Implement:
     *
     * Map<String, Double>
     * getAverageWorkoutDurationPerMember()
     */
    public Map<String, Double> getAverageWorkoutDurationPerMember() {

        Map<String, Integer> totalDuration = new HashMap<>();
        Map<String, Integer> sessionCount = new HashMap<>();

        for(WorkoutSession session: sessions) {

            String memberId = session.getMember().getMemberId();

            totalDuration.put(memberId,
                    totalDuration.getOrDefault(memberId, 0) + session.getDurationMinutes());

            sessionCount.put(memberId,
                    sessionCount.getOrDefault(memberId, 0) + 1);
//            if(!totalDuration.containsKey(memberId)) {
//
//                totalDuration.put(memberId, totalDuration.get(memberId) + session.getDurationMinutes());
//            } else {
//
//                totalDuration.put(memberId, session.getDurationMinutes());
//            }
        }

        Map<String, Double> result = new HashMap<>();

        for (Member member: members) {

            String memberId = member.getMemberId();

            Integer duration = totalDuration.getOrDefault(memberId, 0);

            Integer session = sessionCount.getOrDefault(memberId, 0);

            Double avgDuration = session == 0 ? 0.0 : (double) (duration / session);
            result.put(memberId, avgDuration);
        }

        return result;
    }
}