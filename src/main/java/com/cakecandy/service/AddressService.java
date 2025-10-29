package com.cakecandy.service;

import com.cakecandy.dto.address.AddressRequestDTO;
import com.cakecandy.dto.address.AddressResponseDTO;

import java.util.List;

public interface AddressService {
  List<AddressResponseDTO> listAddresses();
  List<AddressResponseDTO> listAddressesByUserId(Long id);
  AddressResponseDTO getAddressById(Long id);
  AddressResponseDTO saveAddress(AddressRequestDTO requestDTO);
  AddressResponseDTO updateAddressById(Long id, AddressRequestDTO requestDTO);
  void deleteAddressById(Long id);
}
