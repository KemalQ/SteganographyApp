package com.example.steganographyapp.service.Impl;

import com.example.steganographyapp.service.ImageProcessing;
import com.example.steganographyapp.service.MethodEmbedding;
import com.example.steganographyapp.service.StegoService;
import org.bytedeco.opencv.opencv_core.Mat;

import java.util.List;

public class StegoServiceImpl implements StegoService {
    private final ImageProcessing imageProcessing;
    private final MethodEmbedding methodEmbedding;

    public StegoServiceImpl(ImageProcessing imageProcessing, MethodEmbedding methodEmbedding) {
        this.imageProcessing = imageProcessing;
        this.methodEmbedding = methodEmbedding;
    }

    @Override
    public Mat encodeImage(String imagePath, String text) {
        Mat mat = imageProcessing.photoToMat(imagePath);
        Mat blueChannel = imageProcessing.getBlueChannel(mat);
        double[][] array = imageProcessing.matToDoubleArray(blueChannel);
        List<double[][]> arrayOfBlocks = imageProcessing.splitIntoArrayOfBlocks(array);
        arrayOfBlocks = methodEmbedding.embeddingMethodOne(arrayOfBlocks, text);
        double[][] imageArray = imageProcessing.mergeFromArrayOfBlocks(arrayOfBlocks, array.length, array[0].length);
        Mat modifiedBlue = imageProcessing.doubleArrayToMat2(imageArray);
        Mat finalImage = imageProcessing.replaceBlueChannel(mat, modifiedBlue);

        return finalImage;
    }

    @Override
    public String decodeImage(String imagePath) {
        Mat mat = imageProcessing.photoToMat(imagePath);
        Mat blueChannel = imageProcessing.getBlueChannel(mat);
        double[][] array = imageProcessing.matToDoubleArray(blueChannel);
        List<double[][]> arrayOfBlocks = imageProcessing.splitIntoArrayOfBlocks(array);
        return methodEmbedding.extractingMethodOne(arrayOfBlocks);
    }
}
