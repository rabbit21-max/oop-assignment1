public class Hotel {
    private HotelRoom[] rooms;
    private int count;

    public Hotel(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Hotel capacity must be positive."
            );
        }

        rooms = new HotelRoom[capacity];
        count = 0;
    }

    public boolean addRoom(HotelRoom room) {

        if (room == null) {
            throw new IllegalArgumentException(
                    "Room cannot be null."
            );
        }

        if (count == rooms.length) {
            return false;
        }

        for (int i = 0; i < count; i++) {

            if (rooms[i].getRoomNumber() ==
                    room.getRoomNumber()) {

                return false;
            }
        }

        rooms[count] = room;
        count++;

        return true;
    }

    public HotelRoom searchById(int id) {

        for (int i = 0; i < count; i++) {

            if (rooms[i].getId() == id) {
                return rooms[i];
            }
        }

        return null;
    }

    public boolean removeById(int id) {

        for (int i = 0; i < count; i++) {

            if (rooms[i].getId() == id) {

                // Shift elements to the left
                for (int j = i; j < count - 1; j++) {
                    rooms[j] = rooms[j + 1];
                }

                rooms[count - 1] = null;
                count--;

                return true;
            }
        }

        return false;
    }

    public void printAllRooms() {

        if (count == 0) {
            System.out.println("Hotel has no rooms.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(rooms[i]);
        }
    }

    public int getAvailableRooms() {

        int available = 0;

        for (int i = 0; i < count; i++) {

            if (rooms[i].isAvailable()) {
                available++;
            }
        }

        return available;
    }

    public double averageRoomPrice() {

        if (count == 0) {
            return 0.0;
        }

        double total = 0;

        for (int i = 0; i < count; i++) {
            total += rooms[i].getPricePerNight();
        }

        return total / count;
    }

    public int getCount() {
        return count;
    }
}
