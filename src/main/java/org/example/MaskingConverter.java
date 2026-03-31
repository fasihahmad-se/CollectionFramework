package org.example;

import  org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LogEvent;
import org.apache.logging.log4j.core.pattern.LogEventPatternConverter;
import org.apache.logging.log4j.core.pattern.ConverterKeys;
import org.apache.logging.log4j.core.config.plugins.Plugin;
import org.apache.logging.log4j.core.pattern.PatternConverter;

import java.util.regex.Pattern;

@Plugin(name = "MaskingConverter", category = PatternConverter.CATEGORY)
@ConverterKeys({"mask"})
public class MaskingConverter extends LogEventPatternConverter {
    private static final Logger logger = LogManager.getLogger(MaskingConverter.class);
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("password=[^|]+");
    private static final Pattern CNIC_PATTERN = Pattern.compile("cnic=[^|]+");
    private static final Pattern CARD_PATTERN = Pattern.compile("(card|creditcard)=(\\d{12})(\\d{4})");

    protected MaskingConverter(String name, String style) {
        super(name, style);
    }

    public static MaskingConverter newInstance(String[] options) {
        return new MaskingConverter("mask", "mask");
    }

    @Override
    public void format(LogEvent event, StringBuilder toAppendTo) {
        String message = event.getMessage().getFormattedMessage();

        // Mask password
        message = PASSWORD_PATTERN.matcher(message).replaceAll("password=*****");

        // Mask CNIC
        message = CNIC_PATTERN.matcher(message).replaceAll("cnic=*****");

        // Mask credit card (keep last 4 digits)
        message = CARD_PATTERN.matcher(message).replaceAll("$1=************$3");

        toAppendTo.append(message);
    }

    // Single main method inside the same class
    public static void main(String[] args) {

        String username = "fasih123";
        String password = "mySecret123";
        String cnic = "35202-1234567-8";
        String creditcard = "3442948924829442";

        logger.info("UserLogin | username={} | password={} | cnic={} | creditcard={}",
                username, password, cnic, creditcard);
    }
}