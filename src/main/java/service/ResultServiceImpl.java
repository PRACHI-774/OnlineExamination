package service;

import java.util.List;
import java.util.Optional;

import model.ResultModel;
import repository.ResultRepo;
import repository.ResultRepoImpl;

public class ResultServiceImpl implements ResultService {

	ResultRepo repo = new ResultRepoImpl();

	@Override
	public boolean saveResult(ResultModel r) {
		return repo.saveResult(r);
	}

	@Override
	public Optional<List<ResultModel>> getAllResult() {

		List<ResultModel> list = repo.getAllResults();

		if(list.size() > 0) {
			return Optional.of(list);
		}
		else {
			return Optional.empty();
		}
	}
}