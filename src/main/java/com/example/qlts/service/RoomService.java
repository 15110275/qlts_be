package com.example.qlts.service;

import com.example.qlts.dto.RoomRequest;
import com.example.qlts.dto.RoomResponse;
import com.example.qlts.entity.Room;
import com.example.qlts.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Business logic layer for managing meeting rooms.
 */
@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    private Room findRoomOrThrow(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy phòng có ID: " + id));
    }

    private void applyRequest(Room room, RoomRequest request) {
        room.setName(request.getName());
        room.setCapacity(request.getCapacity());
        room.setLocation(request.getLocation());
    }

    private RoomResponse mapToResponse(Room room) {
        return new RoomResponse(room.getId(), room.getName(), room.getCapacity(), room.getLocation());
    }

    public RoomResponse createRoom(RoomRequest request) {
        Room room = new Room();
        applyRequest(room, request);

        Room savedRoom = roomRepository.save(room);
        return mapToResponse(savedRoom);
    }

    public List<RoomResponse> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public RoomResponse getRoomById(Long id) {
        return mapToResponse(findRoomOrThrow(id));
    }

    public RoomResponse updateRoom(Long id, RoomRequest request) {
        Room room = findRoomOrThrow(id);
        applyRequest(room, request);

        Room updatedRoom = roomRepository.save(room);
        return mapToResponse(updatedRoom);
    }

    public void deleteRoom(Long id) {
        Room room = findRoomOrThrow(id);
        roomRepository.delete(room);
    }
}
