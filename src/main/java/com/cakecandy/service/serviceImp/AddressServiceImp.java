package com.cakecandy.service.serviceImp;

import com.cakecandy.dto.address.AddressRequestDTO;
import com.cakecandy.dto.address.AddressResponseDTO;
import com.cakecandy.entity.Address;
import com.cakecandy.entity.User;
import com.cakecandy.mapper.address.AddressMapper;
import com.cakecandy.repository.AddressRepository;
import com.cakecandy.repository.UserRepository;
import com.cakecandy.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImp implements AddressService {
  private final AddressRepository addressRepository;
  private final AddressMapper addressMapper;
  private final UserRepository userRepository;

  @Override
  public List<AddressResponseDTO> listAddresses() {
    return addressRepository
        .findAll()
        .stream()
        .map(addressMapper::toDto)
        .toList();
  }

  @Override
  public List<AddressResponseDTO> listAddressesByUserId(Long id) {
    return addressRepository
        .findAddressByUser_UserId(id)
        .stream()
        .map(addressMapper::toDto)
        .toList();
  }

  @Override
  public AddressResponseDTO getAddressById(Long id) {
    return addressRepository.findById(id)
        .map(addressMapper::toDto)
        .orElseThrow(() -> new RuntimeException("Address not found by ID : " + id));
  }

  @Override
  public AddressResponseDTO saveAddress(AddressRequestDTO requestDTO) {
    User user = userRepository.findById(requestDTO.getUserId())
        .orElseThrow(() -> new RuntimeException("User not found by ID : " + requestDTO.getUserId()));
    Address address = addressMapper.toEntity(requestDTO, user);
    return addressMapper.toDto(addressRepository.save(address));
  }

  public AddressResponseDTO updateAddressById(Long id, AddressRequestDTO requestDTO) {
    Address address = addressRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Address not found by ID : " + id));
    User user = userRepository.findById(requestDTO.getUserId())
        .orElseThrow(() -> new RuntimeException("User not found by ID : " + id));

    address.setCountry(requestDTO.getCountry());
    address.setState(requestDTO.getState());
    address.setProvince(requestDTO.getProvince());
    address.setDistrict(requestDTO.getDistrict());
    address.setAddressLine(requestDTO.getAddressLine());
    address.setAddressReference(requestDTO.getAddressReference());
    address.setAddressType(requestDTO.getAddressType());
    address.setUser(user);

    return addressMapper.toDto(addressRepository.save(address));
  }

  @Override
  public void deleteAddressById(Long id) {
    if (!addressRepository.existsById(id))
      throw new RuntimeException("Address not found by ID : " + id);
    addressRepository.deleteById(id);
  }
}
