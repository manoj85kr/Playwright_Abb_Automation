package com.automation.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Base64;

import org.apache.batik.transcoder.TranscoderException;
import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;

import com.aspose.ocr.AsposeOCR;
import com.aspose.ocr.AsposeOCRException;
import com.aspose.ocr.CharactersAllowedType;
import com.aspose.ocr.InputType;
import com.aspose.ocr.Language;
import com.aspose.ocr.OcrInput;
import com.aspose.ocr.RecognitionResult;
import com.aspose.ocr.RecognitionSettings;

public class CaptchaReader {

	public static String getImageText(String base64Svg) throws TranscoderException, IOException, AsposeOCRException {
		String pngFilePath = convertBase64SVGTextToPNG(base64Svg);

		AsposeOCR ocr = new AsposeOCR();
		OcrInput input = new OcrInput(InputType.SingleImage);
		input.add(pngFilePath);
		input.clearFilters();

		RecognitionSettings settings = new RecognitionSettings();
		settings.setLanguage(Language.Eng);
		settings.setAllowedCharacters(CharactersAllowedType.ALL);

		ArrayList<RecognitionResult> results = ocr.Recognize(input, settings);

		// Clean up temporary files
		deleteFile(pngFilePath);
		deleteFile(pngFilePath.replace(".png", ".svg"));

		String rawText = results.get(0).recognitionText;
		System.out.println("Raw OCR Result: " + rawText);

		// Clean the text
		String cleanText = rawText.replaceAll("[^a-zA-Z0-9]", "").trim();
		System.out.println("Cleaned OCR Text: " + cleanText);

		return cleanText;
	}

	private static String convertBase64SVGTextToPNG(String base64Svg) throws TranscoderException, IOException {
		String base64Content = base64Svg.split(",")[1];
		base64Content = base64Content.replaceAll("stroke=\"?[^\"]*\"?\\s*", "");

		byte[] decodedBytes = Base64.getDecoder().decode(base64Content);
		String svgContent = new String(decodedBytes, StandardCharsets.UTF_8).replaceAll("stroke=\"?[^\"]*\"?\\s*", "");

		String baseFilePath = CommonUiFunctions.getInputString(10);
		String svgPath = baseFilePath + ".svg";
		String pngPath = baseFilePath + ".png";

		Files.write(Paths.get(svgPath), svgContent.getBytes());

		convertSvgToPng(svgPath, pngPath);
		System.out.println("SVG converted to PNG successfully");

		return pngPath;
	}

	private static void convertSvgToPng(String svgPath, String pngPath) {
		PNGTranscoder transcoder = new PNGTranscoder();
		transcoder.addTranscodingHint(PNGTranscoder.KEY_WIDTH, 900f);
		transcoder.addTranscodingHint(PNGTranscoder.KEY_HEIGHT, 900f);

		try (FileInputStream svgFile = new FileInputStream(svgPath);
			 FileOutputStream pngFile = new FileOutputStream(pngPath)) {

			TranscoderInput input = new TranscoderInput(svgFile);
			TranscoderOutput output = new TranscoderOutput(pngFile);
			transcoder.transcode(input, output);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void deleteFile(String fileName) {
		try {
			File file = new File(fileName);
			if (file.exists()) {
				file.delete();
			}
		} catch (Exception ex) {
			System.err.println("Error deleting file: " + ex.getMessage());
		}
	}
}