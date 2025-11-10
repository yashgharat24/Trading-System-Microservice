package com.example.asset.service;

import com.example.asset.dtos.AssetDto;

import java.util.List;

public interface AssetService {
    List<AssetDto> getAll();
    AssetDto getById(long id);
    AssetDto addAsset(AssetDto assetDto);
    AssetDto updateAsset(long id, AssetDto assetDto);
    String deleteAsset(long id);
}
