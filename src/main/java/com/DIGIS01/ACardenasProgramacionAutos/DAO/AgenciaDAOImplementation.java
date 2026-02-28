/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DIGIS01.ACardenasProgramacionAutos.DAO;

import com.DIGIS01.ACardenasProgramacionAutos.ML.Agencia;
import com.DIGIS01.ACardenasProgramacionAutos.ML.Automovil;
import com.DIGIS01.ACardenasProgramacionAutos.ML.Result;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author digis
 */
@Repository
public class AgenciaDAOImplementation implements IAgencia {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public Result GetAll() {
        Result result = new Result();

        try {

            jdbcTemplate.execute("{CALL GETALL (?)}", (CallableStatementCallback<Boolean>) callableStatement -> {

                callableStatement.registerOutParameter(1, java.sql.Types.REF_CURSOR);
                callableStatement.execute();
                ResultSet resultSet = (ResultSet) callableStatement.getObject(1);

                result.objects = new ArrayList<>();

                while (resultSet.next()) {
                    int idAgencia = resultSet.getInt("IDAGENCION");
                    if (!result.objects.isEmpty() && idAgencia == ((Agencia) (result.objects.get(result.objects.size() - 1))).getIdAgencion()) {
                        Automovil automovil = new Automovil();

                        automovil.setIdAuto(resultSet.getInt("IdAuto"));
                        automovil.setMarca(resultSet.getString("Marca"));
                        automovil.setModelo(resultSet.getString("Modelo"));

//                    agencias.add(agencia);
                        ((Agencia) (result.objects.get(result.objects.size() - 1))).Automovil.add(automovil);
                    } else {
                        Agencia agencia = new Agencia();
                        
                        agencia.Automovil = new ArrayList<>();
                        Automovil automovil = new Automovil();
                        
                        agencia.setNumero(resultSet.getString("Numero"));
                        agencia.setNombre(resultSet.getString("NOMBREAGENCIA"));
                        agencia.setEmpleados(resultSet.getInt("Empleados"));
                        agencia.setIdAgencion(resultSet.getInt("IDAGENCION"));
                        
                        

                        automovil.setIdAuto(resultSet.getInt("IdAuto"));
                        automovil.setMarca(resultSet.getString("Marca"));
                        automovil.setModelo(resultSet.getString("Modelo"));
                        
                        agencia.Automovil.add(automovil);
                        result.objects.add(agencia);

                    }

                }

                return true;
            });

            result.correct = true;
        } catch (Exception e) {
            result.correct = false;
            result.error = e.getLocalizedMessage();
            result.ex = e;
        }

        return result;
    }

}
