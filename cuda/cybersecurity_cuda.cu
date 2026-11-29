
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <cuda_runtime.h>

#define MAX_LOGS 100000

__global__ void analyzeLogs(int *logs, int *results, int n) {

    int idx = blockIdx.x * blockDim.x + threadIdx.x;

    if (idx < n) {
        // 1 = suspicious, 0 = normal
        if (logs[idx] == 1) {
            results[idx] = 1;
        } else {
            results[idx] = 0;
        }
    }
}

int main() {

    int n = 10;

    int h_logs[10] = {0, 1, 0, 1, 1, 0, 0, 1, 0, 1};
    int h_results[10];

    int *d_logs, *d_results;

    cudaMalloc(&d_logs, n * sizeof(int));
    cudaMalloc(&d_results, n * sizeof(int));

    cudaMemcpy(d_logs, h_logs, n * sizeof(int),
               cudaMemcpyHostToDevice);

    int threads = 256;
    int blocks = (n + threads - 1) / threads;

    analyzeLogs<<<blocks, threads>>>(d_logs, d_results, n);

    cudaDeviceSynchronize();

    cudaMemcpy(h_results, d_results, n * sizeof(int),
               cudaMemcpyDeviceToHost);

    int suspicious = 0;

    for (int i = 0; i < n; i++) {
        suspicious += h_results[i];
    }

    printf("Total Logs: %d\n", n);
    printf("Suspicious Logs: %d\n", suspicious);
    printf("Normal Logs: %d\n", n - suspicious);

    cudaFree(d_logs);
    cudaFree(d_results);

    return 0;
}
