public class HotelRoomTest {
    public static void main(String[] args) {

        System.out.println("===== HOTEL ROOM TESTS =====");

        HotelRoom room =
                new HotelRoom(101, "Standard", 10000);

        check("Room is created correctly",
                room.getRoomNumber() == 101);

        check("Room can be booked",
                room.bookRoom("Alua"));

        check("Occupied room cannot be booked again",
                !room.bookRoom("Zere"));

        check("Price for 2 nights is correct",
                room.calculateTotalPrice(2) == 20000);

        check("Guest can check out",
                room.checkOut());

        Hotel hotel = new Hotel(1);

        hotel.addRoom(room);

        HotelRoom secondRoom =
                new HotelRoom(102, "Deluxe", 15000);

        check("Full hotel rejects another room",
                !hotel.addRoom(secondRoom));

        Hotel emptyHotel = new Hotel(2);

        check("Empty hotel has zero available rooms",
                emptyHotel.getAvailableRooms() == 0);

        boolean invalidNumberRejected = false;

        try {
            new HotelRoom(-1, "Standard", 10000);
        } catch (IllegalArgumentException e) {
            invalidNumberRejected = true;
        }

        check("Negative room number is rejected",
                invalidNumberRejected);

        boolean invalidPriceRejected = false;

        try {
            new HotelRoom(103, "Standard", -5000);
        } catch (IllegalArgumentException e) {
            invalidPriceRejected = true;
        }

        check("Negative room price is rejected",
                invalidPriceRejected);

        boolean invalidNightsRejected = false;

        try {
            room.calculateTotalPrice(-2);
        } catch (IllegalArgumentException e) {
            invalidNightsRejected = true;
        }

        check("Negative nights are rejected",
                invalidNightsRejected);

        System.out.println("============================");
    }

    public static void check(String name, boolean result) {

        if (result) {
            System.out.println("PASS: " + name);
        } else {
            System.out.println("FAIL: " + name);
        }
    }
}
