package com.example.steganographyapp.service;

import org.bytedeco.opencv.opencv_core.Mat;

public interface StegoService {
    Mat encodeImage(String imagePath, String text);
    String decodeImage(String imagePath);
}
