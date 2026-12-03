package com.example.asyncandroid;

import android.util.Log;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.InputStream;
import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilderFactory;

public class Parser {

    public ArrayList<String> parse(InputStream input) throws Exception {
        Log.d("Parser", "parse() called");

        ArrayList<String> currencies = new ArrayList<>();

        Document document = DocumentBuilderFactory
                .newInstance()
                .newDocumentBuilder()
                .parse(input);

        NodeList nodes = document.getElementsByTagName("Cube");

        for (int i = 0; i < nodes.getLength(); i++) {
            Element element = (Element) nodes.item(i);

            if (element.hasAttribute("currency")
                    && element.hasAttribute("rate")) {

                String currency = element.getAttribute("currency");
                String rate = element.getAttribute("rate");

                currencies.add(currency + " – " + rate);
            }
        }

        return currencies;
    }
}