package main;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import glm.vec._3.Vec3;
import main.java.data.light.Light;

public class LightDataReader {

	public static List<Light> readLightData(String filePath){
        File xmlFile = new File(filePath);
		return readLightData(xmlFile);
	}
	
    public static List<Light> readLightData(File xmlFile) {
    	List<Light> lights = new ArrayList<>();
    	
        Properties properties = new Properties();
        try {
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            NodeList lightList = doc.getElementsByTagName("Light");

            for (int i = 0; i < lightList.getLength(); i++) {
                Node lightNode = lightList.item(i);
                if (lightNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element lightElement = (Element) lightNode;

                    String name = lightElement.getElementsByTagName("Name").item(0).getTextContent();
                    String type = lightElement.getElementsByTagName("Type").item(0).getTextContent();
                    String energy = lightElement.getElementsByTagName("Energy").item(0).getTextContent();

                    Element locationElement = (Element) lightElement.getElementsByTagName("Location").item(0);
                    String locX = locationElement.getAttribute("x");
                    String locY = locationElement.getAttribute("y");
                    String locZ = locationElement.getAttribute("z");
                    
                    Element rotationElement = (Element) lightElement.getElementsByTagName("Rotation").item(0);
                    String rotX = rotationElement.getAttribute("x");
                    String rotY = rotationElement.getAttribute("y");
                    String rotZ = rotationElement.getAttribute("z");

                    Element globalFrontVectorElement = (Element) lightElement.getElementsByTagName("GlobalFrontVector").item(0);
                    String gfvX = globalFrontVectorElement.getAttribute("x");
                    String gfvY = globalFrontVectorElement.getAttribute("y");
                    String gfvZ = globalFrontVectorElement.getAttribute("z");

                    Element colorElement = (Element) lightElement.getElementsByTagName("Color").item(0);
                    String colorR = colorElement.getAttribute("r");
                    String colorG = colorElement.getAttribute("g");
                    String colorB = colorElement.getAttribute("b");

                    properties.setProperty("name", name);
                    properties.setProperty("type", type);
                    properties.setProperty("energy", energy);
                    properties.setProperty("location.x", locX);
                    properties.setProperty("location.y", locY);
                    properties.setProperty("location.z", locZ);
                    properties.setProperty("rotation.x", rotX);
                    properties.setProperty("rotation.y", rotY);
                    properties.setProperty("rotation.z", rotZ);
                    properties.setProperty("globalFrontVector.x", gfvX);
                    properties.setProperty("globalFrontVector.y", gfvY);
                    properties.setProperty("globalFrontVector.z", gfvZ);
                    properties.setProperty("color.r", colorR);
                    properties.setProperty("color.g", colorG);
                    properties.setProperty("color.b", colorB);
                    
                    if(lightElement.getElementsByTagName("ConstantAttenuation").getLength() > 0) {
                    	String constantAttenuation = lightElement.getElementsByTagName("ConstantAttenuation").item(0).getTextContent();
                    	properties.setProperty("constantAttenuation", constantAttenuation);
                    }

                    if(lightElement.getElementsByTagName("LinearAttenuation").getLength() > 0) {
                    	String linearAttenuation = lightElement.getElementsByTagName("LinearAttenuation").item(0).getTextContent();
                    	properties.setProperty("linearAttenuation", linearAttenuation);
                    }

                    if(lightElement.getElementsByTagName("QuadraticAttenuation").getLength() > 0) {
                    	String quatraticAttenuation = lightElement.getElementsByTagName("QuadraticAttenuation").item(0).getTextContent();
                    	properties.setProperty("quadraticAttenuation", quatraticAttenuation);
                    }

                    if (lightElement.getElementsByTagName("SpotSize").getLength() > 0) {
                        String spotSize = lightElement.getElementsByTagName("SpotSize").item(0).getTextContent();
                        properties.setProperty("spotSize", spotSize);
                    }

                    if (lightElement.getElementsByTagName("SpotBlend").getLength() > 0) {
                        String spotBlend = lightElement.getElementsByTagName("SpotBlend").item(0).getTextContent();
                        properties.setProperty("spotBlend", spotBlend);
                    }
                }
                
                Light light = Light.loadLight(properties);
                lights.add(light);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lights;
    }
}
