public class HotelRoom {
    private static int nextId = 1;

    private final int id;
    private final int roomNumber;
    private String roomType;
    private double pricePerNight;
    private boolean booked;
    private String guestName;

    public HotelRoom(int roomNumber, String roomType,
                     double pricePerNight) {

        if (roomNumber <= 0) {
            throw new IllegalArgumentException(
                    "Room number must be positive."
            );
        }

        this.id = nextId++;
        this.roomNumber = roomNumber;

        setRoomType(roomType);
        setPricePerNight(pricePerNight);

        this.booked = false;
        this.guestName = "";
    }

    public HotelRoom(int roomNumber, String roomType) {
        this(roomNumber, roomType, 10000.0);
    }

    public int getId() {
        return id;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isBooked() {
        return booked;
    }

    public String getGuestName() {
        return guestName;
    }

    public void setRoomType(String roomType) {

        if (roomType == null) {
            throw new IllegalArgumentException(
                    "Room type cannot be empty."
            );
        }

        this.roomType = roomType;
    }

    public void setPricePerNight(double pricePerNight) {

        if (pricePerNight <= 0 ||
                Double.isNaN(pricePerNight) ||
                Double.isInfinite(pricePerNight)) {

            throw new IllegalArgumentException(
                    "Price must be positive."
            );
        }

        this.pricePerNight = pricePerNight;
    }

    public boolean bookRoom(String guestName) {

        if (guestName == null) {
            throw new IllegalArgumentException(
                    "Guest name cannot be empty."
            );
        }

        if (booked) {
            return false;
        }

        this.guestName = guestName;
        this.booked = true;

        return true;
    }

    public boolean checkOut() {

        if (!booked) {
            return false;
        }

        this.booked = false;
        this.guestName = "";

        return true;
    }

    public double calculateTotalPrice(int nights) {

        if (nights <= 0) {
            throw new IllegalArgumentException(
                    "Number of nights must be positive."
            );
        }

        return pricePerNight * nights;
    }

    public boolean isAvailable() {
        return !booked;
    }

    @Override
    public String toString() {

        return "HotelRoom{" +
                "ID=" + id +
                ", Room Number=" + roomNumber +
                ", Room Type='" + roomType + '\'' +
                ", Price Per Night=" + pricePerNight +
                ", Booked=" + booked +
                ", Guest Name='" + guestName + '\'' +
                '}';
    }
}
