package br.com.airsistemasweb.git;

import java.io.IOException;
import java.util.logging.Logger;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

public class HttpClientGitExample {

	static Logger LOGGER = Logger.getLogger(HttpClientGitExample.class.getName());

	private final CloseableHttpClient httpClientConnectGit = HttpClients.createDefault();

	public static void main(String[] args) throws Exception {

		HttpClientGitExample objHttpClient = new HttpClientGitExample();

		try {
			
			LOGGER.info("Starting Http GET connection https://github.com");

			objHttpClient.openGetConnection();

		} catch (IOException e) {

			LOGGER.warning(e.getMessage());
		}

		finally {
			
			objHttpClient.close();
		}
	}

	private void close() throws Exception {
		
		httpClientConnectGit.close();
	}

	private void openGetConnection() throws Exception {

		HttpGet request = new HttpGet("https://api.github.com/user/repos");

		request.addHeader("Accept", "application/json");
		request.addHeader("Content-type", "application/json");

		//here your token created in https://github.com/settings/tokens
		request.addHeader("Authorization", "token xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");

		try (CloseableHttpResponse response = httpClientConnectGit.execute(request)) {

			LOGGER.info(response.getStatusLine().toString());
			
			HttpEntity entity = response.getEntity();
			Header headers = entity.getContentType();

			LOGGER.info(headers.toString());

			if (entity != null) {
				String result = EntityUtils.toString(entity);
				LOGGER.info(result);
			}
		} catch (Exception e) {

			LOGGER.warning(e.getMessage());
		}
	}
}		