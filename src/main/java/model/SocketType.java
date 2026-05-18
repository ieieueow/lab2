package model;

public enum SocketType {
    LGA1700("LGA1700"),
    AM4("AM4"),
    AM5("AM5");

    private String name;
    SocketType(String name) { this.name = name; }
    public String getName() { return name; }
    public static SocketType fromString(String s) {
        for (SocketType st : values()) {
            if (st.name.equalsIgnoreCase(s)) return st;
        }
        return null;
    }
}
