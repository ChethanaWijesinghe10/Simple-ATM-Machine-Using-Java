package com.chethanawijesinghe.Server.util;

import com.chethanawijesinghe.Server.dto.RoomDTO;
import com.chethanawijesinghe.Server.entity.Room;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel ="spring" )
public interface ItemMapper {
   // List<RoomDTO> entityListToDTOList(List<Room> rooms);
    ItemMapper INSTANCE = Mappers.getMapper(ItemMapper.class);
    RoomDTO roomDTOToRoom(Room room);
    Room roomDTOToRoom(RoomDTO roomDTO);
}
