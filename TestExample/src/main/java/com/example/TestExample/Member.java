package com.example.TestExample;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;

public class Member {

    private String memberId;
    private String name;
    private MembershipType membershipType;

    public Member(String memberId,
                  String name,
                  MembershipType membershipType) {

        this.memberId = memberId;
        this.name = name;
        this.membershipType = membershipType;
    }

    public String getMemberId() {
        return memberId;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null ||
                getClass() != obj.getClass())
            return false;

        Member other = (Member) obj;

        return Objects.equals(
                memberId,
                other.memberId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(memberId);
    }

    public enum MembershipType {
        GOLD,
        SILVER,
        BRONZE
    }
}