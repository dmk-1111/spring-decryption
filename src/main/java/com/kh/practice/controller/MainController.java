package com.kh.practice.controller;

import com.kh.practice.dto.AESRequest;
import com.kh.practice.dto.ApiResponse;
import com.kh.practice.dto.OrderDTO;
import com.kh.practice.dto.UserDTO;
import com.kh.practice.service.AES;
import com.kh.practice.service.SetAESSecretKey;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "https://vue-encryption-deploy.vercel.app/")
@RestController
@RequestMapping("/api/v1/main")
public class MainController {

    private final AES aes;

    private final SetAESSecretKey setAESSecretKey;

    public MainController(AES aes, SetAESSecretKey setAESSecretKey) throws Exception {
        this.aes = aes;
        this.setAESSecretKey = setAESSecretKey;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<String>> listFruit() {
        List<String> arr = List.of("Apple", "Banana");
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Correctly",arr));
    }

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<UserDTO>> userForm(@RequestBody UserDTO userDTO) {
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Correctly",userDTO));
    }

    @GetMapping("/{keyword}")
    public ResponseEntity<ApiResponse<String>> introduceName(@PathVariable("keyword") String keyword) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Correctly","Hello, my name is " + keyword));
    }

    @GetMapping("/sayHello")
    public ResponseEntity<ApiResponse<String>> sayHello(@RequestParam("keyword") String keyword) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Correctly","Thank you for your " + keyword));
    }

    @GetMapping("/order")
    public ResponseEntity<ApiResponse<OrderDTO>> orderForm(@RequestBody OrderDTO orderDTO) {
        if(orderDTO.getUserId() == 1){
            orderDTO.setUserName("Sok Dara");
        }
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Correctly",orderDTO));
    }

    @GetMapping("/encrypt/{encryptedText}")
    public ResponseEntity<ApiResponse<?>> aesEncrypt(@PathVariable("encryptedText") String encryptedText) throws Exception {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Correctly",aes.encrypt(encryptedText)));
    }

    @GetMapping("/decrypt/{encryptedText}")
    public ResponseEntity<ApiResponse<?>> aesDecrypt(@PathVariable("encryptedText") String encryptedText) throws Exception {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Correctly",aes.decrypt(encryptedText)));
    }

    @PostMapping("/encrypt_")
    public ResponseEntity<ApiResponse<?>> aesEncrypt1(@RequestBody AESRequest aesRequest) throws Exception {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Correctly",setAESSecretKey.encrypt(aesRequest.getEncryptText())));
    }

    @PostMapping("/decrypt_")
    public ResponseEntity<ApiResponse<?>> aesDecrypt1(@RequestBody AESRequest aesRequest) throws Exception {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Correctly",setAESSecretKey.decrypt(aesRequest.getEncryptText())));
    }
}
