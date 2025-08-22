/*


AWS suits
Contains....

 */


package org.example;

import com.amazonaws.ClientConfiguration;

import com.amazonaws.auth.AWSStaticCredentialsProvider;

import com.amazonaws.auth.BasicAWSCredentials;

import com.amazonaws.regions.Regions;

import com.amazonaws.services.recyclebin.AmazonRecycleBin;

import com.amazonaws.services.recyclebin.AmazonRecycleBinClient;

import com.amazonaws.services.recyclebin.AmazonRecycleBinClientBuilder;

import com.amazonaws.services.recyclebin.model.CreateRuleRequest;

public class Main {

    public static void main(String[] args) {

        AmazonRecycleBinClientBuilder amazonRecycleBinClient = AmazonRecycleBinClient.builder();

        amazonRecycleBinClient.setRegion(Regions.US_WEST_1.name());

        amazonRecycleBinClient.setCredentials(new AWSStaticCredentialsProvider(new BasicAWSCredentials("?","?")));

        ClientConfiguration configuration = new ClientConfiguration();

        amazonRecycleBinClient.setClientConfiguration(configuration);

        AmazonRecycleBin amazonRecycleBin = amazonRecycleBinClient.build();

        amazonRecycleBin.createRule(new CreateRuleRequest());


    }
}