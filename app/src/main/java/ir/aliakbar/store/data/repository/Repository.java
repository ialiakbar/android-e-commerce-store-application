package ir.aliakbar.store.data.repository;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;

import java.util.List;

import ir.aliakbar.store.R;
import ir.aliakbar.store.application.MyApplication;
import ir.aliakbar.store.data.entites.Product;
import ir.aliakbar.store.data.entites.User;

public class Repository {
    private static Repository repository;
    private LocalDataSource localDataSource;
    private RemoteDataSource remoteDataSource;

    public SharedPreferences sharedPref;
    public SharedPreferences.Editor editor;

    private Repository(Context context) {
        localDataSource = new LocalDataSource(context);
        sharedPref = context.getSharedPreferences(
                context.getString(R.string.user_info), Context.MODE_PRIVATE);
        editor = sharedPref.edit();
    }

    public static Repository getInstance(Context context) {
        if(repository == null)
            repository = new Repository(context);
        return repository;
    }

    public void insertUser(RepositoryCallback<Void> callback, User... users) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    localDataSource.insertUser(users);
                    callback.onComplete(new Result.Success<>(null));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void getUsers(RepositoryCallback<List<User>> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    List<User> users = localDataSource.getAllUsers();
                    callback.onComplete(new Result.Success<>(users));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void getUserByUsername(String username, RepositoryCallback<List<User>> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    List<User> users = localDataSource.getUserByUsername(username);
                    callback.onComplete(new Result.Success<>(users));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void getLastUserId(RepositoryCallback<Integer> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    int lastId = localDataSource.getLastUserId();
                    callback.onComplete(new Result.Success<>(lastId));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void updatePassword(String username, String email, String md5password, RepositoryCallback<Void> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    localDataSource.updatePassword(username, email, md5password);
                    callback.onComplete(new Result.Success<>(null));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void insertProduct(RepositoryCallback<Void> callback, Product... products) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    localDataSource.insertProduct(products);
                    callback.onComplete(new Result.Success<>(null));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void getProducts(String str, int offset, Boolean isASC, RepositoryCallback<List<Product>> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    List<Product> products = localDataSource.getProducts(str, offset, isASC);
                    callback.onComplete(new Result.Success<>(products));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void getMyProducts(int id, RepositoryCallback<List<Product>> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    List<Product> products = localDataSource.getMyProducts(id);
                    callback.onComplete(new Result.Success<>(products));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void deleteProduct(int id, RepositoryCallback<Void> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    localDataSource.deleteProduct(id);
                    callback.onComplete(new Result.Success<>(null));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void updateProduct(String name, String phone, String group, String imgPath, int price, int id, RepositoryCallback<Void> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    localDataSource.updateProduct(name, phone, group, imgPath, price, id);
                    callback.onComplete(new Result.Success<>(null));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void getProductsNum(RepositoryCallback<Integer> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    int sum = localDataSource.getProductsNum();
                    callback.onComplete(new Result.Success<>(sum));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void getPriceSum(RepositoryCallback<Integer> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    int sum = localDataSource.getPriceSum();
                    callback.onComplete(new Result.Success<>(sum));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void getUsersNum(RepositoryCallback<Integer> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    int n = localDataSource.getUsersNum();
                    callback.onComplete(new Result.Success<>(n));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void getBestUser(RepositoryCallback<List<User>> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    List<User> users = localDataSource.getBestUser();
                    callback.onComplete(new Result.Success<>(users));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void getUsersLoginCount(RepositoryCallback<Integer> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    int count = localDataSource.getUsersLoginCount();
                    callback.onComplete(new Result.Success<>(count));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void increaseLoginCount(int id, RepositoryCallback<Void> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    localDataSource.increaseLoginCount(id);
                    callback.onComplete(new Result.Success<>(null));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void increaseProductCount(int id, RepositoryCallback<Void> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    localDataSource.increaseProductCount(id);
                    callback.onComplete(new Result.Success<>(null));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }

    public void setPriority(int id, boolean b, RepositoryCallback<Void> callback) {
        MyApplication.executorService.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    localDataSource.setPriority(id, b);
                    callback.onComplete(new Result.Success<>(null));
                } catch (Exception e) {
                    callback.onComplete(new Result.Error<>(e));
                }
            }
        });
    }
}
