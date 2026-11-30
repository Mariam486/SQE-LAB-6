
package com.sqelab.lab06;

public class Student {

    private final String id;
    private final String name;
    private final String phone;
    private final boolean feePaid;

    public Student(String id, String name, String phone, boolean feePaid) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.feePaid = feePaid;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isFeePaid() {
        return feePaid;
    }
}
