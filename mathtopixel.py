'''
Sampling :
Converting a continuse image to discrete ieces
Quantization limiting the intesity value



'''
import numpy as np
import matplotlib.pyplot as plt

# Create simple gradient image
x = np.linspace(0, 255, 256)
image = np.tile(x, (256,1))

plt.imshow(image, cmap='gray')
plt.title("Original 8-bit Image")
plt.show()