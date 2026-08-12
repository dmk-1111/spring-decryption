docker rm -f sp-api-decrypt-con

docker rmi -f spring-api-decrypt

docker build -t spring-api-decrypt .

docker run -d -p 8080:8080 --name sp-api-decrypt-con spring-api-decrypt