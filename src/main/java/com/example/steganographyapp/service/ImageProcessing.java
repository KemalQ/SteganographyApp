package com.example.steganographyapp.service;

import javafx.scene.image.Image;
import org.bytedeco.opencv.opencv_core.Mat;

import java.util.List;

public interface ImageProcessing {
    Mat photoToMat(String filePath);

    Image matToImage(Mat mat);

    Mat cropToMultipleOf8(Mat image);

    Mat getBlueChannel(Mat image);

    double[][] matToDoubleArray(Mat blueChannel);
    List<double[][]> splitIntoArrayOfBlocks(double[][] channel);
    public double[][] mergeFromArrayOfBlocks(List<double[][]> blocks, int imageHeight, int imageWidth);

    double[][] dct(double[][] input);
    double[][] idct(double[][] input);
}
