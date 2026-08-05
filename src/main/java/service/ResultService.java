package service;

import java.util.List;
import java.util.Optional;

import model.ResultModel;

public interface ResultService {

	boolean saveResult(ResultModel r);

	Optional<List<ResultModel>> getAllResult();
}