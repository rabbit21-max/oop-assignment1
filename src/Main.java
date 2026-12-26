public class Main {

    public static void main(String[] args) {

        Hotel hotel = new Hotel(3);

        HotelRoom room1 =
                new HotelRoom(101, "Standard", 10000);

        HotelRoom room2 =
                new HotelRoom(102, "Deluxe", 15000);

        HotelRoom room3 =
                new HotelRoom(103, "Suite");

        System.out.println("*** ADDING ROOMS ***");

        System.out.println("Room 101 added: " +
                hotel.addRoom(room1));

        System.out.println("Room 102 added: " +
                hotel.addRoom(room2));

        System.out.println("Room 103 added: " +
                hotel.addRoom(room3));

        HotelRoom room4 =
                new HotelRoom(104, "Standard", 12000);

        System.out.println("Room 104 added: " +
                hotel.addRoom(room4));

        HotelRoom duplicate =
                new HotelRoom(101, "Deluxe", 20000);

        System.out.println("Duplicate room added: " +
                hotel.addRoom(duplicate));

        System.out.println("\n*** ALL HOTEL ROOMS ***");
        hotel.printAllRooms();

        System.out.println("\n*** GETTERS AND SETTERS ***");

        room1.setRoomType("Premium Standard");
        room1.setPricePerNight(11000);

        System.out.println("Room type: " +
                room1.getRoomType());

        System.out.println("Room price: " +
                room1.getPricePerNight());

        System.out.println("\n*** BOOKING ***");

        System.out.println("Booking room 101: " +
                room1.bookRoom("Alua"));

        System.out.println("Is room 101 available? " +
                room1.isAvailable());

        System.out.println("Booking occupied room: " +
                room1.bookRoom("Zere"));

        System.out.println("\n*** PRICE CALCULATION ***");

        System.out.println("Price for 3 nights: " +
                room1.calculateTotalPrice(3));

        System.out.println("\n*** CHECKOUT ***");

        System.out.println("Checkout successful: " +
                room1.checkOut());

        System.out.println("Is room 101 available now? " +
                room1.isAvailable());

        System.out.println("\n*** SEARCH ROOM ***");

        HotelRoom found = hotel.searchById(room2.getId());

        if (found != null) {
            System.out.println("Room found: " + found);
        } else {
            System.out.println("Room not found.");
        }

        System.out.println("\n*** HOTEL STATISTICS ***");

        System.out.println("Total rooms: " +
                hotel.getCount());

        System.out.println("Available rooms: " +
                hotel.getAvailableRooms());

        System.out.println("Average room price: " +
                hotel.averageRoomPrice());

        System.out.println("\n*** REMOVE ROOM ***");

        System.out.println("Room removed: " +
                hotel.removeById(room2.getId()));

        System.out.println("Total rooms after removal: " +
                hotel.getCount());

        System.out.println("\n*** REMAINING ROOMS ***");
        hotel.printAllRooms();

        hotel.removeById(room1.getId());
        hotel.removeById(room3.getId());

        System.out.println("\n*** EMPTY HOTEL ***");

        hotel.printAllRooms();

        System.out.println("Average room price: " +
                hotel.averageRoomPrice());

        System.out.println("\n*** VALIDATION ***");

        try {
            HotelRoom invalidRoom =
                    new HotelRoom(0, "Standard", 10000);

        } catch (IllegalArgumentException e) {

            System.out.println("Rejected: " +
                    e.getMessage());
        }
    }
}