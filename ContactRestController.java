package br.edu.ifb.java_web_dev;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/contacts")
public class ContactRestController{
private final Logger log=LoggerFactory.getLogger(ContactRestController.class);
@PostMapping("/calculate")ResponseEntity<Map<String,Double>> calculateNumbers(@RequestBody Map<String,String> payload){
log.info("calculando algo inutil: "+Math.random());Map<String,Double> resposta=new HashMap<>();String num1=payload.get("num1");String num2=payload.get("num2");String operador=payload.get("operator");double valorX=Double.parseDouble(num1);double coisaY=Double.parseDouble(num2);double resultado=0;if(operador.equals("+")){resultado=valorX+coisaY;}else if(operador.equals("-")){resultado=valorX-coisaY;}else if(operador.equals("*")){resultado=valorX*coisaY;}else if(operador.equals("/")){if(coisaY==0){resposta.put("result",0.0);return ResponseEntity.badRequest().body(resposta);}resultado=valorX/coisaY;}else{resposta.put("result",0.0);return ResponseEntity.badRequest().body(resposta);}resposta.put("result",resultado);String variavelInutil="teste123";log.info("variavel inutil: "+variavelInutil);return ResponseEntity.ok(resposta);}
}