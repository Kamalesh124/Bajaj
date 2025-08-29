package com.example.bfhl.service;

import com.example.bfhl.dto.DataRequest;
import com.example.bfhl.dto.DataResponse;
import com.example.bfhl.util.AlternateCapsUtil;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Service
public class BfhlService {

    private static final String FULL_NAME_LOWER = "john_doe";
    private static final String DOB_DDMMYYYY = "17091999";
    private static final String EMAIL = "john@xyz.com";
    private static final String ROLL = "ABCD123";

    private static final Pattern NUMERIC = Pattern.compile("^-?\\d+$");
    private static final Pattern ALPHA = Pattern.compile("^[A-Za-z]+$");
    private static final Pattern ALNUM = Pattern.compile("^[A-Za-z0-9]+$");

    public DataResponse process(DataRequest req) {
        List<String> input = req.getData();

        List<String> evens = new ArrayList<>();
        List<String> odds = new ArrayList<>();
        List<String> alphaTokensUpper = new ArrayList<>();
        List<String> specials = new ArrayList<>();

        BigInteger sum = BigInteger.ZERO;
        List<Character> allLettersInOrder = new ArrayList<>();

        for (String token : input) {
            if (token == null) continue;

            if (NUMERIC.matcher(token).matches()) {

                BigInteger n = new BigInteger(token);
                if (n.mod(BigInteger.TWO).equals(BigInteger.ZERO)) {
                    evens.add(token);
                } else {
                    odds.add(token);
                }
                sum = sum.add(n);
            } else if (ALPHA.matcher(token).matches()) {
                alphaTokensUpper.add(token.toUpperCase());
            } else if (ALNUM.matcher(token).matches()) {
                specials.add(token);
            } else {
                specials.add(token);
            }


            for (char c : token.toCharArray()) {
                if (Character.isLetter(c)) {
                    allLettersInOrder.add(c);
                }
            }
        }

        String concat = AlternateCapsUtil.reverseAlternatingCaps(allLettersInOrder);

        DataResponse resp = new DataResponse();
        resp.setIs_success(true);
        resp.setUser_id(FULL_NAME_LOWER + "_" + DOB_DDMMYYYY);
        resp.setEmail(EMAIL);
        resp.setRoll_number(ROLL);
        resp.setEven_numbers(evens);
        resp.setOdd_numbers(odds);
        resp.setAlphabets(alphaTokensUpper);
        resp.setSpecial_characters(specials);
        resp.setSum(sum.toString());
        resp.setConcat_string(concat);
        return resp;
    }
}